package service.impl;

import db.Database;
import models.Phone;
import service.PhoneService;

import java.util.List;

public class PhoneServiceImpl implements PhoneService {
    private Database database;

    public PhoneServiceImpl(Database database) {
        this.database = database;
    }

    @Override
    public String addPhone(Phone phone) {
        database.getPhones().add(phone);
        return "Phone successfully added!";
    }

    @Override
    public Phone getPhoneById(int phoneId) {
        return database.getPhones().stream()
                .filter(phone -> phone.getId() == phoneId)
                .findFirst().orElse(null);
    }

    @Override
    public Phone updatePhoneNameById(int phoneId, String newName) {
        return database.getPhones().stream()
                .filter(phone -> phone.getId() == phoneId)
                .findFirst().map(phone -> {phone.setModel(newName);
                return phone;}).orElse(null);

    }

    @Override
    public List<Phone> getAllPhones() {
        return List.of();
    }

    @Override
    public List<Phone> getAllPhonesByBrand(String brand) {
        return List.of();
    }

    @Override
    public void deletePhoneById(int phoneId) {

    }
}
