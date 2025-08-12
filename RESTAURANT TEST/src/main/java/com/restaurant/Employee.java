
package com.restaurant;

public class Employee {
    private String id;
    private String name;
    private String role;
    public Employee(String id, String name, String role){
        if(id==null||id.isEmpty()) throw new IllegalArgumentException("id");
        if(name==null||name.isEmpty()) throw new IllegalArgumentException("name");
        if(role==null||role.isEmpty()) throw new IllegalArgumentException("role");
        this.id=id; this.name=name; this.role=role;
    }
    public String getId(){ return id; }
    public String getName(){ return name; }
    public String getRole(){ return role; }
}
