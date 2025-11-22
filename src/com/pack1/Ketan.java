package com.pack1;

import java.util.*;
public class Ketan{
    public static void main(String[] args) {
        
        System.out.println("1. Using List Interface Reference:");
        List<String> list = new ArrayList<>();  // Using ArrayList implementation of List
        list.add("Charry");
        list.add("Banana");
        list.add("Orange");
        list.add("Mango");
        
        System.out.println("List: " + list);
        
        System.out.println("Element at index 1: " + list.get(1));
        list.remove("Banana");
        System.out.println("List after removing 'Banana': " + list);

       
        System.out.println("\n2. Using Set Interface Reference:");
        Set<String> set = new HashSet<>();  // Using HashSet implementation of Set
        set.add("Red");
        set.add("Blue");
        set.add("Green");
         set.add("Yellow");
        
        System.out.println("Set: " + set);
        
        set.add("Blue"); 
        System.out.println("Set after attempting to add duplicate 'Blue': " + set);

        
        System.out.println("\n3. Using Queue Interface Reference:");
        Queue<String> queue = new LinkedList<>();  
        queue.add("First");
        queue.add("Second");
        queue.add("Third");
        queue.add("Fourth");
        
        System.out.println("Queue: " + queue);
       
        System.out.println("Removed element from Queue: " + queue.poll());
        System.out.println("Queue after poll: " + queue);

        
        System.out.println("\n4. Using Map Interface Reference:");
        Map<String, Integer> map = new HashMap<>();  // Using HashMap implementation of Map
        map.put("Ketan", 20);
        map.put("Naman", 21);
        map.put("Rushi", 22);
        
        System.out.println("Map: " + map);
      
        System.out.println("Age of Naman: " + map.get("Naman"));

       
        map.remove("Ketan");
        System.out.println("Map after removing 'Ketan': " + map);
   
      
        if (map.containsKey("Rushi")) {
            System.out.println("Rushi is in the map.");
        }
    }
}


