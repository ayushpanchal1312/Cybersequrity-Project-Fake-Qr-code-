package com.example.qrdemo.controller;

import com.example.qrdemo.model.Registration;
import com.example.qrdemo.repo.RegistrationRepository;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

@Controller
public class RegistrationController {

    @Autowired
    private RegistrationRepository repo;

    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("registrations", repo.findAll());
        return "index";
    }

    @GetMapping("/register")
    public String showRegistrationForm() {
        return "register";
    }

    @PostMapping("/register")
    public String handleRegistration(
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String city,
            @RequestParam(required = false, defaultValue = "N/A") String batteryLevel,
            @RequestParam(required = false, defaultValue = "N/A") String location) {

        Registration registration = new Registration();
        registration.setName(name);
        registration.setEmail(email);
        registration.setCity(city);
        registration.setBatteryLevel(batteryLevel);
        registration.setLocation(location);

        Registration savedRegistration = repo.save(registration);
        return "redirect:/success/" + savedRegistration.getId();
    }

    @GetMapping("/success/{id}")
    public String showSuccessPage(@PathVariable Long id, Model model) {
        repo.findById(id).ifPresent(registration -> model.addAttribute("registration", registration));
        return "success";
    }

    @GetMapping(value = "/qr", produces = MediaType.IMAGE_PNG_VALUE)
    @ResponseBody
    public byte[] generateQr(@RequestParam String text) throws WriterException, IOException {
        QRCodeWriter qrCodeWriter = new QRCodeWriter();
        BitMatrix bitMatrix = qrCodeWriter.encode(text, BarcodeFormat.QR_CODE, 250, 250);
        ByteArrayOutputStream pngOutput = new ByteArrayOutputStream();
        MatrixToImageWriter.writeToStream(bitMatrix, "PNG", pngOutput);
        return pngOutput.toByteArray();
    }
}