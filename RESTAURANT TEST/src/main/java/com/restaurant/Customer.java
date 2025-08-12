
package com.restaurant;

public class Customer {
    private String id;
    private String name;
    private int loyaltyPoints;
    public Customer(String id, String name) {
        if (id==null || id.isEmpty()) throw new IllegalArgumentException("id");
        if (name==null || name.isEmpty()) throw new IllegalArgumentException("name");
        this.id=id; this.name=name; this.loyaltyPoints=0;
    }
    public String getId(){ return id; }
    public String getName(){ return name; }
    public int getLoyaltyPoints(){ return loyaltyPoints; }
    public void addPoints(int p){ if (p<0) throw new IllegalArgumentException("points"); loyaltyPoints += p; }
    public void redeemPoints(int p){ if (p<0 || p>loyaltyPoints) throw new IllegalArgumentException("points"); loyaltyPoints -= p; }
}
