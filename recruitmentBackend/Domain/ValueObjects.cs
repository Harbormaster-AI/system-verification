using System.ComponentModel.DataAnnotations.Schema;

namespace recruitmentBackend.Domain;


    [ComplexType]
    public record Money(
    decimal Amount,
    string Currency
    );


    [ComplexType]
    public record Address(
    string Street,
    string City,
    string State,
    string PostalCode,
    string Country
    );


    [ComplexType]
    public record EmailAddress(
    string Value
    );


    [ComplexType]
    public record PhoneNumber(
    string CountryCode,
    string Number
    );


    [ComplexType]
    public record URL(
    string Value
    );


    [ComplexType]
    public record Percentage(
    decimal Value
    );


    [ComplexType]
    public record Duration(
    int Minutes
    );


    [ComplexType]
    public record CompensationRange(
    decimal MinAmount,
    decimal MaxAmount,
    string Currency
    );


    [ComplexType]
    public record DateRange(
    DateOnly StartDate,
    DateOnly EndDate
    );

