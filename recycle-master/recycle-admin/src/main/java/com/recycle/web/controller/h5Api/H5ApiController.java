package com.recycle.web.controller.h5Api;

import com.recycle.common.config.RecycleConfig;
import com.recycle.common.config.ServerConfig;
import com.recycle.common.core.domain.AjaxResult;
import com.recycle.common.utils.file.FileUploadUtils;
import com.recycle.common.utils.file.ImageUtils;
import com.recycle.common.utils.file.MimeTypeUtils;
import com.recycle.h5api.service.H5apiService;
import com.recycle.system.service.ISysConfigService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/h5")
public class H5ApiController {

    @Autowired
    private H5apiService h5apiService;

    @Autowired
    private ISysConfigService configService;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private ServerConfig serverConfig;

    @GetMapping("/map")
    public String map() {return "h5/map";}

    /**
     * 通用上传请求（单个）
     */
    @PostMapping("/upload/{openId}")
    @ResponseBody
    public AjaxResult uploadFile(@PathVariable("openId") String openId, MultipartFile file) throws Exception
    {
        try
        {
            // 上传文件路径
            String filePath = RecycleConfig.getImgPath();
            // 上传并返回新文件名称
            String fileName = FileUploadUtils.upload(filePath, file);

            //获取文件后缀，如果是照片就进行压缩
            String suffix = fileName.substring(fileName.lastIndexOf('.') + 1).toLowerCase();
            for (String format : MimeTypeUtils.IMAGE_EXTENSION) {
                if (format.equalsIgnoreCase(suffix)) {
                    String imgPath = RecycleConfig.getProfile()+ fileName.replace("/profile","");
                    ImageUtils.compressImg(imgPath);//压缩图片
                }
            }
            String url = serverConfig.getUrl() + fileName;
            return AjaxResult.success("上传成功",url);
        }
        catch (Exception e)
        {
            return AjaxResult.error(e.getMessage());
        }
    }


    /**
     * 获取文件扩展名（带点）
     */
    private static String getFileExtension(String fileName) {
        if (fileName == null || !fileName.contains(".")) {
            return "";
        }
        return fileName.substring(fileName.lastIndexOf("."));
    }

}