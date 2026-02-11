package org.example.Data;

import java.util.Date;

public class Inquiry {

    static Integer nextCodeVal = 0;
    int code;
    String description;
    Date creationDate;
    Date 	LocalDateTime;

    public Inquiry() {
        this.code = 0;
        this.LocalDateTime = LocalDateTime;
        this.creationDate = creationDate ;
        this.description = "";
    }

    public void fillDataByUser(int code, String description, Date localDateTime, Date creationDate){
        this.code = code;
        this.description = description;
        LocalDateTime = localDateTime;
        this.creationDate = creationDate;
    }
}
