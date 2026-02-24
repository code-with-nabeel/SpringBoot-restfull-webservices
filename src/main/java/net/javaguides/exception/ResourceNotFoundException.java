package net.javaguides.exception;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value= HttpStatus.NOT_FOUND)
public class ResourceNotFoundException extends RuntimeException{

    private String resourcesName;
    private  String fieldName;
    private  Long filedValue;

    public ResourceNotFoundException(String resourcesName,String fieldName,Long filedValue){
        super(String.format("%sot found with %s :  '%s' ",resourcesName,fieldName,filedValue));
        this.resourcesName=resourcesName;
        this.fieldName=fieldName;
        this.filedValue=filedValue;
    }
}
