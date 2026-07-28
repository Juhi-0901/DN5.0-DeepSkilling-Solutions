package com.deepskilling.loan;

public class Loan {
    private String number;
    private String type;
    private double loan;
    private double emi;
    private int tenure;
    public Loan() {}
    public Loan(String number, String type, double loan, double emi, int tenure) {
        this.number = number; this.type = type; this.loan = loan; this.emi = emi; this.tenure = tenure;
    }
    public String getNumber() { return number; } public String getType() { return type; }
    public double getLoan() { return loan; } public double getEmi() { return emi; } public int getTenure() { return tenure; }
    public void setNumber(String s) { this.number = s; } public void setType(String s) { this.type = s; }
    public void setLoan(double d) { this.loan = d; } public void setEmi(double d) { this.emi = d; } public void setTenure(int i) { this.tenure = i; }
}
