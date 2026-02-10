package org.example.onepiece.exception;

public sealed class PersonajeException extends Exception
    permits PersonajeException.NotFoundException, PersonajeException.StorageException, PersonajeException.ValidationException
{
    public static Object ValidationException;

    public PersonajeException(String mensaje){
        super(mensaje);
    }

    public static final class NotFoundException extends PersonajeException{

        public NotFoundException(String mensaje){
            super(mensaje);
        }
    }

    public static final class StorageException extends PersonajeException{
        public StorageException(String mensaje){
            super(mensaje);
        }
    }

    public static final class ValidationException extends PersonajeException{
        public ValidationException (String mensaje){
            super(mensaje);
        }
    }
}
