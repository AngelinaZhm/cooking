package com.cooking.controller;

import com.cooking.model.ContactMessage;
import com.cooking.repository.ContactRepository;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class ContactController {

    private final ContactRepository contactRepository;

    public ContactController(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

    @PostMapping("/contacts/send")
    public String receiveContactForm(
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String message,
            RedirectAttributes redirectAttributes) {

        ContactMessage contactMessage = new ContactMessage(name, email, message);

        contactRepository.save(contactMessage);

        redirectAttributes.addFlashAttribute("successMessage", "Дякуємо! Ваше повідомлення надіслано.");

        return "redirect:/contacts";
    }
}