package model;

import java.util.Date;

/**
 * @className: Comment
 * @author: Lin
 * @描述: 用户评价实体
 * @date: 2023/10/05 15:00
 * @version: 1.0
 */
public class Comment {
    private int id;
    private int goodsId;
    private int userId;
    private String content;
    private int rating;
    private Date createTime;
    private User user; // 评价用户信息
    
    // getter和setter方法
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public int getGoodsId() {
        return goodsId;
    }
    
    public void setGoodsId(int goodsId) {
        this.goodsId = goodsId;
    }
    
    public int getUserId() {
        return userId;
    }
    
    public void setUserId(int userId) {
        this.userId = userId;
    }
    
    public String getContent() {
        return content;
    }
    
    public void setContent(String content) {
        this.content = content;
    }
    
    public int getRating() {
        return rating;
    }
    
    public void setRating(int rating) {
        this.rating = rating;
    }
    
    public Date getCreateTime() {
        return createTime;
    }
    
    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }
    
    public User getUser() {
        return user;
    }
    
    public void setUser(User user) {
        this.user = user;
    }
    
    @Override
    public String toString() {
        return "Comment [id=" + id + ", goodsId=" + goodsId + ", userId=" + userId + ", content=" + content
                + ", rating=" + rating + ", createTime=" + createTime + ", user=" + user + "]";
    }
}