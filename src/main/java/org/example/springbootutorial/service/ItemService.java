package org.example.springbootutorial.service;

import org.example.springbootutorial.models.Item;
import org.example.springbootutorial.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemService {

    @Autowired
    private ItemRepository itemRepository;

    public void addItem(Item item){
        itemRepository.save(item);
    }
    public List<Item> getAllItems(){
        return itemRepository.findAll();
    }

}
