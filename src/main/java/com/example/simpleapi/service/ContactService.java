package com.example.simpleapi.service;

import com.example.simpleapi.dto.ApiResponse;
import com.example.simpleapi.model.Contact;
import com.example.simpleapi.repository.ContactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContactService {

//    private final ContactRepository contactRepository;
//
//    public ContactService(ContactRepository contactRepository){
//
//        this.contactRepository = contactRepository;
//    }


    @Autowired
    private ContactRepository contactRepository;



    public ApiResponse<List<Contact>> getAllContacts(){
        List<Contact> contactList = contactRepository.findAll();

        return new ApiResponse<>(200, "All contacts retreived", contactList);
    }

    public ApiResponse<Contact> addContact(Contact contact){
        Contact savedContact = contactRepository.save(contact);

        return new ApiResponse<>(201, "Contact Saved", savedContact);
    }

    public ApiResponse<?> deleteContact(int id){
        if(contactRepository.findById(id).isPresent()){
            contactRepository.deleteById(id);
            return new ApiResponse<>(204, "Contact Deleted Successfully", null);
        }
        return new ApiResponse<>(404, "Contact Not Found", null);
    }

    public ApiResponse<Contact> updateContact(int id, Contact updatedData){
        return contactRepository.findById(id)
                .map(existingContact -> {
                    existingContact.setName(updatedData.getName());
                    existingContact.setPhoneNumber(updatedData.getPhoneNumber());
                    contactRepository.save(existingContact);
                    return new ApiResponse<>(200, "Contact Uupdated Successfully", existingContact);
                })
                .orElse(new ApiResponse<>(404, "Contact Not Found", null));
    }

}
