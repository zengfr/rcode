package com.recycle.web.controller.wxApi;

import com.recycle.common.config.RecycleConfig;
import com.recycle.common.config.ServerConfig;
import com.recycle.common.core.controller.BaseController;
import com.recycle.common.core.domain.AjaxResult;
import com.recycle.common.utils.StringUtils;
import com.recycle.common.utils.file.FileUploadUtils;
import com.recycle.common.utils.file.FileUtils;
import com.recycle.system.service.ISysConfigService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Tag(name = "上传文件接口", description = "文件上传相关接口")
@Controller
@RequestMapping("/r2Api/upload")
public class UploadApiController extends BaseController {

    private static final String FILE_DELIMETER = ",";

    @Autowired
    private ServerConfig serverConfig;

    @Autowired
    private ISysConfigService configService;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Operation(summary = "文件上传(单个)")
    @PostMapping("/file")
    @ResponseBody
    public AjaxResult uploadFile(MultipartFile file) throws Exception
    {
        try
        {
            // 上传文件路径
            String filePath = RecycleConfig.getUploadPath();
            // 上传并返回新文件名称
            String fileName = FileUploadUtils.upload(filePath, file);
            String domain = RecycleConfig.getDomain();
            String url = (domain != null ? domain : serverConfig.getUrl()) + fileName;
            AjaxResult ajax = AjaxResult.success();
            ajax.put("url", url);
            ajax.put("fileName", fileName);
            ajax.put("newFileName", FileUtils.getName(fileName));
            ajax.put("originalFilename", file.getOriginalFilename());
            return ajax;
        }
        catch (Exception e)
        {
            return AjaxResult.error(e.getMessage());
        }
    }

    @Operation(summary = "文件上传(多个)")
    @PostMapping("/files")
    @ResponseBody
    public AjaxResult uploadFiles(List<MultipartFile> files) throws Exception
    {
        try
        {
            // 上传文件路径
            String filePath = RecycleConfig.getUploadPath();
            List<String> urls = new ArrayList<String>();
            List<String> fileNames = new ArrayList<String>();
            List<String> newFileNames = new ArrayList<String>();
            List<String> originalFilenames = new ArrayList<String>();
            for (MultipartFile file : files)
            {
                // 上传并返回新文件名称
                String fileName = FileUploadUtils.upload(filePath, file);
                String domain = RecycleConfig.getDomain();
                String url = (domain != null ? domain : serverConfig.getUrl()) + fileName;
                urls.add(url);
                fileNames.add(fileName);
                newFileNames.add(FileUtils.getName(fileName));
                originalFilenames.add(file.getOriginalFilename());
            }
            AjaxResult ajax = AjaxResult.success();
            ajax.put("urls", StringUtils.join(urls, FILE_DELIMETER));
            ajax.put("fileNames", StringUtils.join(fileNames, FILE_DELIMETER));
            ajax.put("newFileNames", StringUtils.join(newFileNames, FILE_DELIMETER));
            ajax.put("originalFilenames", StringUtils.join(originalFilenames, FILE_DELIMETER));
            return ajax;
        }
        catch (Exception e)
        {
            return AjaxResult.error(e.getMessage());
        }
    }


    @Operation(summary = "上转头像")
    @PostMapping("/avatar")
    @ResponseBody
    public AjaxResult uploadAvatar(MultipartFile file, String openId) {
        String fileName = RecycleConfig.getAvatar()+"/"+ openId+".jpg";
        String filePath = RecycleConfig.getProfile()+"/"+ fileName;
        // 上传并返回新文件名称file
        if(uploadFile(file,filePath)){
            String domain= configService.selectConfigByKey("wx.domain");
            String url = domain + "/profile/"+fileName;
            updateUserAvatar(openId,url);
            return AjaxResult.success("上传成功",url);
        }else {
            return AjaxResult.error("上传失败");
        }
    }

    public void updateUserAvatar(String openId,String avatar){
        String updateSql = "update t_wx_user set avatar='"+avatar+"' where openid='"+openId+"'";
        jdbcTemplate.execute(updateSql);
    }

    /**
     * 上传文件到服务器
     * @param file 需要上传的文件
     * @param finalPath 文件存放的服务器路径
     * @return 上传成功返回true，失败返回false
     */
    private boolean uploadFile(MultipartFile file, String finalPath){
        deleteFile(finalPath);
        File dest = new File(finalPath);
        //判断文件父目录是否存在
        if(!dest.getParentFile().exists()){
            dest.getParentFile().mkdir();
        }
        //上传文件到服务器，相当于将内存的文件输出到服务器，OutputStream,需要try....catch....
        try {
            //保存文件
            file.transferTo(dest);
            return true;
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
            return false;
        }
    }
    /**
     * 删除文件
     *
     * @param filePath 文件
     * @return
     */
    public boolean deleteFile(String filePath)
    {
        boolean flag = false;
        File file = new File(filePath);
        // 路径为文件且不为空则进行删除
        if (file.isFile() && file.exists())
        {
            flag = file.delete();
        }
        return flag;
    }

}
