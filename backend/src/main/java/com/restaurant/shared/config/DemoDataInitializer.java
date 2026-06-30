package com.restaurant.shared.config;

import com.restaurant.inventory.domain.InventoryItem;
import com.restaurant.inventory.repository.InventoryItemRepository;
import com.restaurant.menu.domain.MenuItem;
import com.restaurant.menu.domain.MenuItemIngredient;
import com.restaurant.menu.repository.MenuItemRepository;
import com.restaurant.tables.domain.RestaurantTable;
import com.restaurant.tables.repository.RestaurantTableRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Component @Order(20) @RequiredArgsConstructor
public class DemoDataInitializer implements ApplicationRunner {
 private final RestaurantTableRepository tables; private final InventoryItemRepository inventory; private final MenuItemRepository menu;
 @Override @Transactional public void run(ApplicationArguments args){
  if(tables.count()==0){
   tables.saveAll(List.of(table(1,2,"Salón"),table(2,4,"Salón"),table(3,6,"Terraza"),table(4,4,"Terraza")));
  }
  if(inventory.count()==0){
   inventory.saveAll(List.of(item("CARNE-001","Carne vacuna","kg","20","5","8500"),item("PAN-001","Pan de hamburguesa","unidad","100","20","350"),item("PAPA-001","Papa","kg","30","8","1200"),item("BEBIDA-001","Gaseosa","unidad","48","12","900")));
  }
  if(menu.count()==0){
   var all=inventory.findByDeletedFalseOrderByName();
   var burger=new MenuItem();burger.setName("Hamburguesa de la casa");burger.setDescription("Carne, pan y papas");burger.setCategory("Principales");burger.setPrice(new BigDecimal("12500"));
   ingredient(burger,all.stream().filter(x->x.getSku().equals("CARNE-001")).findFirst().orElseThrow(),"0.200");
   ingredient(burger,all.stream().filter(x->x.getSku().equals("PAN-001")).findFirst().orElseThrow(),"1");
   ingredient(burger,all.stream().filter(x->x.getSku().equals("PAPA-001")).findFirst().orElseThrow(),"0.250");
   var drink=new MenuItem();drink.setName("Gaseosa");drink.setDescription("Botella individual");drink.setCategory("Bebidas");drink.setPrice(new BigDecimal("3000"));
   ingredient(drink,all.stream().filter(x->x.getSku().equals("BEBIDA-001")).findFirst().orElseThrow(),"1");
   menu.saveAll(List.of(burger,drink));
  }
 }
 private RestaurantTable table(int n,int capacity,String sector){var t=new RestaurantTable();t.setNumber(n);t.setCapacity(capacity);t.setSector(sector);return t;}
 private InventoryItem item(String sku,String name,String unit,String stock,String min,String price){var i=new InventoryItem();i.setSku(sku);i.setName(name);i.setUnit(unit);i.setCurrentStock(new BigDecimal(stock));i.setMinimumStock(new BigDecimal(min));i.setPurchasePrice(new BigDecimal(price));return i;}
 private void ingredient(MenuItem m,InventoryItem item,String quantity){var i=new MenuItemIngredient();i.setMenuItem(m);i.setInventoryItem(item);i.setQuantity(new BigDecimal(quantity));m.getIngredients().add(i);}
}
