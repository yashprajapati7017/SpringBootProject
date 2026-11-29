package com.springsecurity.blogappapis.Service;

import com.springsecurity.blogappapis.Dto.PostResponceDto;
import org.springframework.web.multipart.MultipartFile;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

public interface ImageUploadService {

    String UploadImage(String path,MultipartFile file) throws IOException;
    InputStream gatchImage(String path,String fileName) throws FileNotFoundException;

}
