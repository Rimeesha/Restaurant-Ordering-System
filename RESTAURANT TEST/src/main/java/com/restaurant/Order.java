
package com.restaurant;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private List<OrderItem> items = new ArrayList<>();

    public void addItem(OrderItem item){ if (item==null) throw new IllegalArgumentException("item"); items.add(item); }
    public boolean removeItem(String name){
        return items.removeIf(i->i.getName().equals(name));
    }
    public double getTotal(){
        return items.stream().mapToDouble(OrderItem::total).sum();
    }
    public int getItemCount(){ return items.size(); }
    public void clear(){ items.clear(); }
}
