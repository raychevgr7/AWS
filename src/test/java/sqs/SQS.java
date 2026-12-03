package sqs;

import java.util.Date;

public interface SQS {

    /**
     * For another time
     */

    String queueName = "testQueue" +
            new Date().getTime();
}
