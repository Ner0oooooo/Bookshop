package service;

import dao.CommentDao;
import model.Comment;

import java.sql.SQLException;
import java.util.List;

/**
 * @className: CommentService
 * @author: Lin
 * @描述: 用户评价Service
 * @date: 2023/10/05 15:00
 * @version: 1.0
 */
public class CommentService {
    private CommentDao cDao = new CommentDao();
    
    // 提交评价
    public int submitComment(Comment comment) {
        try {
            // 检查用户是否已经评价过该商品
            Comment existingComment = cDao.selectCommentByUserIdAndGoodsId(comment.getUserId(), comment.getGoodsId());
            if (existingComment != null) {
                // 用户已经评价过，返回0表示失败
                return 0;
            }
            
            // 插入新评价
            return cDao.insertComment(comment);
        } catch (SQLException e) {
            e.printStackTrace();
            return -1;
        }
    }
    
    // 根据商品id获取评价列表
    public List<Comment> getCommentsByGoodsId(int goodsId) {
        try {
            return cDao.selectCommentsByGoodsId(goodsId);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    // 根据商品id获取评价数量
    public int getCommentCountByGoodsId(int goodsId) {
        try {
            return cDao.getCommentCountByGoodsId(goodsId);
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }
    
    // 检查用户是否已经评价过该商品
    public boolean hasCommented(int userId, int goodsId) {
        try {
            Comment comment = cDao.selectCommentByUserIdAndGoodsId(userId, goodsId);
            return comment != null;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}