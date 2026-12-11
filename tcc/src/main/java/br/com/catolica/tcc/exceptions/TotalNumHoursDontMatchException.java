package br.com.catolica.tcc.exceptions;

public class TotalNumHoursDontMatchException extends RuntimeException
{
    public TotalNumHoursDontMatchException(String message)
    {
        super(message);
    }
}
