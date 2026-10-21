package org.dummyjson.objects;


import lombok.Getter;
import lombok.Setter;

import java.security.CryptoPrimitive;
import java.util.List;

@Getter
@Setter
public class UsersListResponse {

    private List<Users> users;

    @Getter
    @Setter
    public static class Users {

        private Integer id;
        private String firstname;
        private String lastname;
        private String maidenName;
        private Integer age;
        private String gender;
        private String email;
        private String phone;
        private String username;
        private String password;
        private String birthDate;
        private String image;
        private String bloodGroup;
        private Double height;
        private Double weight;
        private String eyeColor;
        private String domain;
        private String ip;
        private String postalCode;
        private String state;

        private List<Hair> hair;
        private List<Address> address;
        private List<Coordinates> coordinates;
        private List<Bank> bank;
        private List<Company> company;
        private List<Crypto> crypto;

        @Getter
        @Setter
        public static class Hair {
            private String color;
            private String type;
        }

        @Getter
        @Setter
        public static class Address {
            private String address;
            private String city;
        }

        @Getter
        @Setter
        public static class Coordinates {
            private Double lat;
            private Double lng;

        }

        @Getter
        @Setter
        public static class Bank {
            private String cardExpire;
            private String cardNumber;
            private String cardType;
            private String currency;
            private String iban;
        }

        @Getter
        @Setter
        public static class Company {
            private String address;
            private String department;
            private String name;
            private String title;


        }

        @Getter
        @Setter
        public static class Crypto {
            private String coin;
            private String wallet;
            private String network;


        }
    }
}
