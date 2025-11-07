package dao;

import model.Comment;
import model.User;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;
import org.apache.commons.dbutils.ResultSetHandler;
import utils.DataSourceUtils;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * @className: CommentDao
 * @author: Lin
 * @描述: 用户评价DAO
 * @date: 2023/10/05 15:00
 * @version: 1.0
 */
public class CommentDao {
    // 插入评价
    public int insertComment(Comment comment) throws SQLException {
        QueryRunner r = new QueryRunner(DataSourceUtils.getDataSource());
        String sql = "insert into comment(goods_id, user_id, content, rating) values(?, ?, ?, ?)";
        return r.update(sql, comment.getGoodsId(), comment.getUserId(), comment.getContent(), comment.getRating());
    }
    
    // 根据商品id查询评价
    public List<Comment> selectCommentsByGoodsId(int goodsId) throws SQLException {
        QueryRunner r = new QueryRunner(DataSourceUtils.getDataSource());
        String sql = "select c.id, c.goods_id, c.user_id, c.content, c.rating, c.create_time, u.username " +
                     "from comment c inner join user u on c.user_id = u.id " +
                     "where c.goods_id = ? order by c.create_time desc";
        
        // 使用自定义ResultSetHandler来处理结果
        ResultSetHandler<List<Comment>> handler = new ResultSetHandler<List<Comment>>() {
            @Override
            public List<Comment> handle(ResultSet rs) throws SQLException {
                List<Comment> comments = new ArrayList<>();
                while (rs.next()) {
                    Comment comment = new Comment();
                    comment.setId(rs.getInt("id"));
                    comment.setGoodsId(rs.getInt("goods_id"));
                    comment.setUserId(rs.getInt("user_id"));
                    comment.setContent(rs.getString("content"));
                    comment.setRating(rs.getInt("rating"));
                    comment.setCreateTime(rs.getTimestamp("create_time"));
                    
                    // 设置用户信息
                    User user = new User();
                    user.setUsername(rs.getString("username"));
                    comment.setUser(user);
                    
                    comments.add(comment);
                }
                return comments;
            }
        };
        
        return r.query(sql, handler, goodsId);
    }
    
    // 根据商品id查询评价数量
    public int getCommentCountByGoodsId(int goodsId) throws SQLException {
        QueryRunner r = new QueryRunner(DataSourceUtils.getDataSource());
        String sql = "select count(*) from comment where goods_id = ?";
        return r.query(sql, new org.apache.commons.dbutils.handlers.ScalarHandler<Long>()).intValue();
    }
    
    // 根据用户id和商品id查询评价
    public Comment selectCommentByUserIdAndGoodsId(int userId, int goodsId) throws SQLException {
        QueryRunner r = new QueryRunner(DataSourceUtils.getDataSource());
        String sql = "select * from comment where user_id = ? and goods_id = ?";
        return r.query(sql, new BeanHandler<Comment>(Comment.class), userId, goodsId);
    }
}