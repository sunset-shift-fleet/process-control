package cn.ideabuffer.process.core.exceptions;

import java.io.Serial;

/**
 * @author sangjian.sj
 * @date 2020/06/09
 */
public class IllegalCatchGrammarException extends RuntimeException {

    @Serial
    private static final long serialVersionUID = -8176155638196985794L;

    public IllegalCatchGrammarException() {
    }

    public IllegalCatchGrammarException(String message) {
        super(message);
    }

    public IllegalCatchGrammarException(String message, Throwable cause) {
        super(message, cause);
    }

    public IllegalCatchGrammarException(Throwable cause) {
        super(cause);
    }

    public IllegalCatchGrammarException(String message, Throwable cause, boolean enableSuppression,
        boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
