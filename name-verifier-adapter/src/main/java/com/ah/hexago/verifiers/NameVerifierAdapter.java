package com.ah.hexago.verifiers;

import com.ah.hexago.domain.ports.NameVerifierService;

public class NameVerifierAdapter implements NameVerifierService {


    @Override
    public boolean verifyName(String name) {

        name = name.trim();
        if (name.length() != 0 && checkNameIsAphabeticOnly(name)){
            return  true;
        }

        return false;
    }

    private boolean checkNameIsAphabeticOnly(String name) {

        return name.matches("[a-zA-Z ]+");
    }

}
