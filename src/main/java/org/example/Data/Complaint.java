package org.example.Data;

import java.util.Date;

public class Complaint extends Inquiry{

    int code;
    String description;
    Date creationDate;
    Date 	LocalDateTime;
    String assignedBranch;


    public void fillDataByUser(int code, String description, Date localDateTime, Date creationDate){
        this.code = code;
        this.description = description;
        LocalDateTime = localDateTime;
        this.creationDate = creationDate;
    }

    public Complaint() {
    }

    public  void  handling(int code, String descripton){
        System.out.println("The system takes care of, code: "+ code+"description: "+descripton);

    }
}
