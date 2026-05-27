package invex.employees.application.dto;

import java.io.Serializable;

public class ErrorDto implements Serializable {
    private String error;
    private String message;
    private int code;
    private String date;

    public ErrorDto(){
        super();
    }

    public ErrorDto(String error, String message, int code, String date) {
        this.error = error;
        this.message = message;
        this.code = code;
        this.date = date;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    @Override
    public String toString() {
        return "ErrorDto{" +
                "error='" + error + '\'' +
                ", message='" + message + '\'' +
                ", code=" + code +
                ", date='" + date + '\'' +
                '}';
    }
}
