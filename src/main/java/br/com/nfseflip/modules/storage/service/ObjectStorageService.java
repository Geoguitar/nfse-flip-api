package br.com.nfseflip.modules.storage.service;
import io.minio.*;
import io.minio.http.Method;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.io.InputStream;
import java.util.concurrent.TimeUnit;

@Service
public class ObjectStorageService {

 private final MinioClient minio;
 private final String bucket;
 public ObjectStorageService(MinioClient minio,@Value("${app.storage.bucket}") String bucket){this.minio=minio;this.bucket=bucket;}
 public void put(String key,InputStream stream,long size,String contentType){
  try {
   if(!minio.bucketExists(BucketExistsArgs.builder().bucket(bucket).build())) minio.makeBucket(MakeBucketArgs.builder().bucket(bucket).build());
   minio.putObject(PutObjectArgs.builder().bucket(bucket).object(key).stream(stream,size,-1).contentType(contentType).build());
  } catch(Exception e){
   throw new IllegalStateException("Falha ao armazenar objeto",e);
  }
 }
 public String presignedGet(String key){
  try{
   return minio.getPresignedObjectUrl(GetPresignedObjectUrlArgs.builder().method(Method.GET).bucket(bucket).object(key).expiry(5,TimeUnit.MINUTES).build());
  } catch(Exception e){
   throw new IllegalStateException("Falha ao gerar URL",e);
  }
 }
}
