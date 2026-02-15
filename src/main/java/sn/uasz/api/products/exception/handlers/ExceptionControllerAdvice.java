package sn.uasz.api.products.exception.handlers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import sn.uasz.api.products.exception.ImpossibleAjouterProduit;

@ControllerAdvice
public class ExceptionControllerAdvice {
     @ExceptionHandler(value = ImpossibleAjouterProduit.class)
     public  final ResponseEntity<String> handleUserFailException(ImpossibleAjouterProduit exception){
          return  new ResponseEntity<>(exception.getMessage(), HttpStatus.BAD_REQUEST);
     }

}
