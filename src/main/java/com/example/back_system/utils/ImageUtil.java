package com.example.back_system.utils;

import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.File;
import java.util.UUID;

@Component
public class ImageUtil {
    @Resource
    private RedisCache redisCache;

    /**
     * 单张图片保存处理程序
     * @param file       图片文件
     * @param folderName 指定保存的文件夹
     * @return String 新文件名
     */
    public static String imageHandler(MultipartFile file, String id, String folderName) {
        // 获取文件名
        String fileName = file.getOriginalFilename();
        // 获取文件后缀名
        assert fileName != null;
        String suffixName = fileName.substring(fileName.lastIndexOf("."));
        // 重新生成文件名
        fileName = id + suffixName;
        // 指定本地文件夹存储图片
        String filePath = "C:\\Users\\漂流派\\Desktop\\test\\" + folderName + "/";
        try {
            //将图片以指定文件名保存到指定文件夹
            file.transferTo(new File(filePath + fileName));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return fileName;
    }

    /**
     * 多张图片保存处理程序
     * @param files 图片列表
     * @param folderName 指定保存的文件夹
     * @return String
     */
    public static String imageArrayHandler(MultipartFile[] files, String folderName) {
        StringBuilder str = new StringBuilder();
        for (MultipartFile file : files) {
            //获取文件名
            String fileName = file.getOriginalFilename();
            //获取文件后缀名
            assert fileName != null;
            String suffixName = fileName.substring(fileName.lastIndexOf("."));
            //重新生成文件名
            fileName = UUID.randomUUID() + suffixName;
            //指定本地文件夹存储图片
            String filePath = "C:\\Users\\漂流派\\Desktop\\test\\" + folderName + "/";
            try {
                //将图片以指定文件名保存到指定文件夹
                file.transferTo(new File(filePath + fileName));
            } catch (Exception e) {
                e.printStackTrace();
            }
            str.append(fileName).append(",");
        }
        str.deleteCharAt(str.length() - 1);
        return str.toString();
    }

    /**
     * 将数据库的图片拼接成可访问地址
     * @param str 图片名
     * @param folderName 文件夹名
     * @return String
     */
    public static String imagePathAccessible(String str, String folderName) {
        if(str.isEmpty()) {
            return "no image";
        }
        String[] fruits = str.split(",");
        StringBuilder str1 = new StringBuilder();
        for (String fruit : fruits) {
            str1.append("http://localhost:8080/test/").append(folderName).append("/").append(fruit)
                    .append("?").append(System.currentTimeMillis()).append(",");
        }
        str1.deleteCharAt(str1.length() - 1);
        return str1.toString();
    }

//    /**
//     * 将c转为存储地址
//     * @param str
//     * @return
//     */
//    public String imageConversionPath(String str, String fileName) {
//        String[] fruits = str.split(",");
//        StringBuilder str1 = new StringBuilder();
//        for (String fruit : fruits) {
//            String str2 = fruit.replace("C:\\Users\\漂流派\\Desktop\\test\\" + fileName + "/", "") + ",";
//            str1.append(str2);
//        }
//        str1.deleteCharAt(str1.length() - 1);
//        return str1.toString();
//    }

//    /**
//     * 删除服务器中的图片
//     * @param str 图片名
//     * @return
//     */
//    public String imageDelete(String str, String fileName) {
//        String[] fruits = str.split(",");
//        StringBuilder str1 = new StringBuilder();
//        for (String fruit : fruits) {
//            str1.append("C:\\Users\\漂流派\\Desktop\\test\\").append(fileName).append("/").append(fruit).append(",");
//        }
//        str1.deleteCharAt(str1.length() - 1);
//        return str1.toString();
//    }

}
