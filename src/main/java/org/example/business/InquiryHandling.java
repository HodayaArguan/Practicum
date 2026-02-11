package org.example.business;

import org.example.Data.Complaint;
import org.example.Data.Inquiry;
import org.example.Data.Question;
import org.example.Data.Request;

import java.util.Scanner;

public class InquiryHandling {

    private Inquiry currentInquiry;
    Scanner scan=new Scanner(System.in);
    public  void createInquiry (){
        System.out.println("insert 1:question, 2:request, 3:complaint");
        int x = scan.nextInt();
        switch(x){
            case 1:
                currentInquiry = new Question();
            case 2:
                currentInquiry = new Request();
            case 3:
                currentInquiry = new Complaint()
        }

    }
}
