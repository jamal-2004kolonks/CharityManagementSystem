/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author alsar
 */
class Donor {

    static int nextId = 1;
    int id;
    String name;
    String phone;
    double amount;
    String date;

    public Donor(String name, String phone, double amount, String date) {
        this.id = nextId++;
        this.name = name;
        this.phone = phone;
        this.amount = amount;
        this.date = date;
    }
}


