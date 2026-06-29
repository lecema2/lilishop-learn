package cn.lili.listener;

import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.common.message.MessageExt;
import org.apache.rocketmq.spring.annotation.MessageModel;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.apache.rocketmq.spring.annotation.SelectorType;
import org.apache.rocketmq.spring.core.RocketMQListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RocketMQMessageListener(
        topic = "${lili.data.rocketmq.other-topic}",
        consumerGroup = "${lili.data.rocketmq.other-group}" + "-article-view",
        selectorType = SelectorType.TAG,
        selectorExpression = "ARTICLE_VIEW",
        messageModel = MessageModel.CLUSTERING
)
public class ArticleViewListener implements RocketMQListener<MessageExt> {

    @Override
    public void onMessage(MessageExt message) {
        String articleId = new String(message.getBody());
        log.info("Article view event received, articleId: {}", articleId);
    }
}