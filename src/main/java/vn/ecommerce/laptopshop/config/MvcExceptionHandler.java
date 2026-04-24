package vn.ecommerce.laptopshop.config;

import org.springframework.http.HttpStatus;
import org.springframework.validation.BindException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.ModelAndView;

import vn.ecommerce.laptopshop.exception.BusinessException;
import vn.ecommerce.laptopshop.exception.ResourceNotFoundException;

@ControllerAdvice
public class MvcExceptionHandler {

    @ExceptionHandler(NumberFormatException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ModelAndView handleNumberFormatException(NumberFormatException exception) {
        ModelAndView mav = new ModelAndView("error/400");
        mav.addObject("message", "Tham số không hợp lệ");
        return mav;
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ModelAndView handleIllegalArgumentException(IllegalArgumentException exception) {
        ModelAndView mav = new ModelAndView("error/400");
        mav.addObject("message", exception.getMessage());
        return mav;
    }

    @ExceptionHandler(IllegalStateException.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ModelAndView handleIllegalStateException(IllegalStateException exception) {
        ModelAndView mav = new ModelAndView("error/500");
        mav.addObject("message", exception.getMessage());
        return mav;
    }

    @ExceptionHandler(BindException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ModelAndView handleBindException(BindException exception) {
        ModelAndView mav = new ModelAndView("error/400");
        String message = "Dữ liệu nhập không hợp lệ";
        if (exception.getBindingResult().hasFieldErrors()) {
            message = exception.getBindingResult().getFieldErrors().get(0).getDefaultMessage();
        }
        mav.addObject("message", message);
        return mav;
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ModelAndView handleResourceNotFoundException(ResourceNotFoundException exception) {
        ModelAndView mav = new ModelAndView("error/404");
        mav.addObject("message", exception.getMessage());
        return mav;
    }

    @ExceptionHandler(BusinessException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ModelAndView handleBusinessException(BusinessException exception) {
        ModelAndView mav = new ModelAndView("error/400");
        mav.addObject("message", exception.getMessage());
        return mav;
    }

    @ExceptionHandler(ResponseStatusException.class)
    public ModelAndView handleResponseStatusException(ResponseStatusException exception) {
        HttpStatus status = HttpStatus.valueOf(exception.getStatusCode().value());
        String viewName = switch (status) {
            case NOT_FOUND -> "error/404";
            case FORBIDDEN -> "client/auth/deny";
            case BAD_REQUEST -> "error/400";
            default -> "error/500";
        };

        ModelAndView mav = new ModelAndView(viewName);
        String reason = exception.getReason();
        if (reason == null) {
            reason = "Không thể xử lý yêu cầu";
        }
        mav.addObject("message", reason);
        return mav;
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ModelAndView handleGenericException(Exception exception) {
        ModelAndView mav = new ModelAndView("error/500");
        mav.addObject("message", "Đã xảy ra lỗi hệ thống");
        return mav;
    }
}