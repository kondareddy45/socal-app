package com.social.app.model;

import jakarta.persistence.*;

@Entity
public class Post {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

private String caption;

private String imageUrl;

@ManyToOne
@JoinColumn(name="user_id")
private User user;

public Post(){}

public Long getId(){ return id; }

public String getCaption(){ return caption; }

public String getImageUrl(){ return imageUrl; }

public User getUser(){ return user; }

public void setCaption(String caption){ this.caption=caption; }

public void setImageUrl(String imageUrl){ this.imageUrl=imageUrl; }

public void setUser(User user){ this.user=user; }

}
