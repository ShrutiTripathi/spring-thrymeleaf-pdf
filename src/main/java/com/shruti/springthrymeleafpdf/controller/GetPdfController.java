package com.shruti.springthrymeleafpdf.controller;


import com.shruti.springthrymeleafpdf.service.GetPdfFileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class GetPdfController {

    private GetPdfFileService getPdfFileService;

    @Autowired
    public GetPdfController(GetPdfFileService getPdfFileService) {
        this.getPdfFileService = getPdfFileService;
    }

    @GetMapping("/pdfFile")
    public String getPdf(){
        return "getPdfFile";
    }

    @GetMapping("/createPdf")
    public String pdfFile(){
        getPdfFileService.createPdf();
        return "redirect:/pdfFile";
    }
}