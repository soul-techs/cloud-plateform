package com.myriade.platform.application.repositories;

import com.myriade.platform.application.modeles.Item;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemRepository extends JpaRepository<Item, Long> {

}
