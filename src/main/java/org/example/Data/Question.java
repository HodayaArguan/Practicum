package org.example.Data;

import java.util.Date;

public class Question extends Inquiry{

    int code;
    String description;
    Date creationDate;
    Date 	LocalDateTime;

    public Question( ) {

    }

    public void fillDataByUser(int code, String description, Date localDateTime, Date creationDate){
        this.code = code;
        this.description = description;
        LocalDateTime = localDateTime;
        this.creationDate = creationDate;
    }
}
