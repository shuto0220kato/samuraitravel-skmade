package com.example.samuraitravel.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.samuraitravel.entity.House;
import com.example.samuraitravel.entity.Review;
import com.example.samuraitravel.entity.User;

public interface ReviewRepository extends JpaRepository<Review, Integer> {
	public List<Review> findTop6ByHouseOrderByCreatedAtDesc(House house); // 6件だけの検索だからPageじゃなくてListで受ける
	public Review findByHouseAndUser(House house, User user); // HouseとUserのエンティティからレビューを検索する
	public long countByHouse(House house); // Houseでレビューを検索し、その総数をlongで受ける
    public Page<Review> findByHouseOrderByCreatedAtDesc(House house, Pageable pageable); // Houseでレビューを検索し、CreatedAtの降順に並べてページネーションする
}
