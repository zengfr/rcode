package com.recycle.common.utils.file;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.net.URL;
import java.net.URLConnection;
import java.util.Arrays;
import cn.hutool.core.io.FileUtil;
import org.apache.poi.util.IOUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.recycle.common.config.RecycleConfig;
import com.recycle.common.constant.Constants;
import com.recycle.common.utils.StringUtils;

import javax.imageio.ImageIO;

/**
 * 图片处理工具类
 *
 * @author recycle
 */
public class ImageUtils
{
    private static final Logger log = LoggerFactory.getLogger(ImageUtils.class);

    public static byte[] getImage(String imagePath)
    {
        InputStream is = getFile(imagePath);
        try
        {
            return IOUtils.toByteArray(is);
        }
        catch (Exception e)
        {
            log.error("图片加载异常 {}", e);
            return null;
        }
        finally
        {
            IOUtils.closeQuietly(is);
        }
    }

    public static InputStream getFile(String imagePath)
    {
        try
        {
            byte[] result = readFile(imagePath);
            result = Arrays.copyOf(result, result.length);
            return new ByteArrayInputStream(result);
        }
        catch (Exception e)
        {
            log.error("获取图片异常 {}", e);
        }
        return null;
    }

    /**
     * 读取文件为字节数据
     *
     * @param url 地址
     * @return 字节数据
     */
    public static byte[] readFile(String url)
    {
        InputStream in = null;
        try
        {
            if (url.startsWith("http"))
            {
                // 网络地址
                URL urlObj = new URL(url);
                URLConnection urlConnection = urlObj.openConnection();
                urlConnection.setConnectTimeout(30 * 1000);
                urlConnection.setReadTimeout(60 * 1000);
                urlConnection.setDoInput(true);
                in = urlConnection.getInputStream();
            }
            else
            {
                // 本机地址
                String localPath = RecycleConfig.getProfile();
                String downloadPath = localPath + StringUtils.substringAfter(url, Constants.RESOURCE_PREFIX);
                in = new FileInputStream(downloadPath);
            }
            return IOUtils.toByteArray(in);
        }
        catch (Exception e)
        {
            log.error("获取文件路径异常 {}", e);
            return null;
        }
        finally
        {
            IOUtils.closeQuietly(in);
        }
    }

    /**
     * 压缩图片
     * @param filePath 文件绝对路径
     */
    public static void compressImg(String filePath){
        try {
            String fileExtension = filePath.substring(filePath.lastIndexOf(".")+1);
            File imageFile = new File(filePath); // 替换为图片文件路径
            BufferedImage image = ImageIO.read(imageFile);
            if(StringUtils.isNotNull(image)){
                int height = image.getHeight();
                int width = image.getWidth();
                //高度小于400的压缩
                if(height > 800){
                    int targetWidth = width /2;
                    int targetHeight = height / 2;
                    BufferedInputStream inputStream1 = FileUtil.getInputStream(filePath);
                    ByteArrayOutputStream outputStream1 = new ByteArrayOutputStream(1024);
                    resizeImage(inputStream1,outputStream1,fileExtension,targetWidth, targetHeight);
                    FileUtil.writeBytes(outputStream1.toByteArray(), filePath);
                }
            }else {
                imageFile.delete();
            }
        } catch (IOException e) {
            //抛出异常
            System.out.println("图片压缩出错："+e.getMessage());
        }
    }

    private static void resizeImage(InputStream inputStream, OutputStream outputStream, String fileExtension,int targetWidth, int targetHeight) throws IOException {
        int imageType = BufferedImage.TYPE_INT_RGB;
        if("png".equals(fileExtension)){
            imageType = BufferedImage.TYPE_INT_ARGB;
        }
        BufferedImage to = new BufferedImage(targetWidth, targetHeight, imageType);
        Graphics2D g2d = to.createGraphics();
        if("png".equals(fileExtension)){
            // 重要配置Transparency.TRANSLUCENT，指定透明度为半透明
            to = g2d.getDeviceConfiguration().createCompatibleImage(targetWidth, targetHeight, Transparency.TRANSLUCENT);
        }
        g2d.dispose();
        g2d = to.createGraphics();
        BufferedImage bi2 = ImageIO.read(inputStream);

        // 重要配置Image.SCALE_SMOOTH，配置缩放平滑度
        Image from = bi2.getScaledInstance(targetWidth, targetHeight, Image.SCALE_SMOOTH);

        g2d.drawImage(from, 0, 0, null);
        g2d.dispose();
        ImageIO.write(to, fileExtension, outputStream);
    }
}
