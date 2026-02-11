package org.example.Data;

import javax.xml.crypto.Data;
import java.util.Date;

public class Request extends Inquiry{
    int code;
    String description;
    Date creationDate;
    Date 	LocalDateTime;

    public Request() {

    }

    public void fillDataByUser(int code, String description, Date localDateTime, Date creationDate){
        this.code = code;
        this.description = description;
        LocalDateTime = localDateTime;
        this.creationDate = creationDate;
    }

}
