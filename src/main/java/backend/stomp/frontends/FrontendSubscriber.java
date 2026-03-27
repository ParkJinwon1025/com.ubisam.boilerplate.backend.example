package backend.stomp.frontends;



import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.JsonNode;

import backend.rest.sessions.SessionRepository;
import io.u2ware.common.stomp.client.WebsocketStompClient;
import io.u2ware.common.stomp.client.WebsocketStompClientHandler;
import io.u2ware.common.stomp.client.config.WebsocketStompProperties;

@Component
public class FrontendSubscriber implements WebsocketStompClientHandler{


    protected Log logger = LogFactory.getLog(getClass());


    protected @Autowired SessionRepository nodeRepository;
    protected @Autowired WebsocketStompProperties properties;

    @Override
    public String getDestination() {
        return properties.getSubscriptions().get("frontends");
    }


    @Override
    public void handleFrame(WebsocketStompClient client, JsonNode message) {

        logger.info("RECEIVED: "+ message);
    }
}