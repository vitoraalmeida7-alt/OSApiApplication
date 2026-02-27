
package br.dev.borges.OSApiApplication.domain.exception;

/*
import br.dev.borges.OSApiApplication.api.exceptionhandler.ProblemaException;
import java.time.LocalDateTime;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
*/

public class DomainException extends RuntimeException 
{
    private static final long serialVersionUID = 1L;
    
    public DomainException(String message)
    {
        super (message);
    }
    
   /* @ExceptionHandler(DomainException.class)
    public ResponseEntity<Object> handleDomaiinException(DomainException ex, WebRequest request)
    {
        var status = HttpStatus.BAD_REQUEST;
        ProblemaException problema = new ProblemaException();
        problema.setStatus(status.value());
        problema.setTitulo(ex.getMessage());
        problema.setDataHora(LocalDateTime.now());
        
        return handleExceptionInternal(ex, problema, new HttpHeader(), status, request)
    }*/
}
