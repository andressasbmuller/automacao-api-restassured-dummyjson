package com.sicredi.objects.response;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class UsersListResponse {

    private List<Users> users;

    private Integer total;
    private Integer skip;
    private Integer limit;

    @Getter
    @Setter
    public static class Users {

        private Integer id;
        private String firstName;
        private String lastName;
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
        private String macAddress;
        private String university;
        private String ein;
        private String ssn;
        private String userAgent;
        private String role;

        private Address address;
        private Hair hair;
        private Bank bank;
        private Company company;
        private Crypto crypto;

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
            private String state;
            private String stateCode;
            private String postalCode;
            private Coordinates coordinates;
            private String country;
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
            private String department;
            private String name;
            private String title;
            private Address address;
        }

        @Getter
        @Setter
        public static class Crypto {
            private String coin;
            private String wallet;
            private String network;


        }

    }
    public static class UsersListResponseBuilder {
        private List<Users> users;
        private Integer total;
        private Integer skip;
        private Integer limit;

        public UsersListResponseBuilder setUsers(List<Users> users) {
            this.users = users;
            return this;
        }

        public UsersListResponseBuilder setTotal(Integer total) {
            this.total = total;
            return this;
        }

        public UsersListResponseBuilder setSkip(Integer skip) {
            this.skip = skip;
            return this;
        }

        public UsersListResponseBuilder setLimit(Integer limit) {
            this.limit = limit;
            return this;
        }

        public UsersListResponse build() {
            UsersListResponse response = new UsersListResponse();
            response.setUsers(users);
            response.setTotal(total);
            response.setSkip(skip);
            response.setLimit(limit);
            return response;
        }
    }
}
