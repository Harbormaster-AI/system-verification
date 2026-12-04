
using System.ComponentModel.DataAnnotations;
using System.Collections.Generic;
using demo.Contracts;

namespace demo.Domain;

public class Bank : IValidatableObject
{
    public Guid Id { get; set; } = Guid.NewGuid();

    [Required]
    [Length(0, int.MaxValue)]
    public required virtual long BankId { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string Name { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string LegalName { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual BIC SwiftBic { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string HeadquartersCountry { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string Website { get; set; }
    [Length(0, int.MaxValue)]
    public virtual ICollection<Branch> Branches { get; set; } = new List<Branch>();
    [Length(0, int.MaxValue)]
    public virtual ICollection<BankingProduct> Products { get; set; } = new List<BankingProduct>();
    [Length(0, int.MaxValue)]
    public virtual ICollection<Customer> Customers { get; set; } = new List<Customer>();
    [Length(0, int.MaxValue)]
    public virtual ICollection<Account> Accounts { get; set; } = new List<Account>();
    [Length(0, int.MaxValue)]
    public virtual ICollection<PaymentCard> PaymentCards { get; set; } = new List<PaymentCard>();
    [Length(0, int.MaxValue)]
    public virtual ICollection<LoanAccount> LoanAccounts { get; set; } = new List<LoanAccount>();
    [Length(0, int.MaxValue)]
    public virtual ICollection<ExchangeRate> ExchangeRates { get; set; } = new List<ExchangeRate>();
    [Length(0, int.MaxValue)]
    public virtual ICollection<Consent> Consents { get; set; } = new List<Consent>();
    [Length(0, int.MaxValue)]
    public virtual ICollection<ThirdPartyProvider> ThirdPartyProviders { get; set; } = new List<ThirdPartyProvider>();

    public static Bank FromRequest(BankRequest request)
    {
        return new Bank
        {
            Id = request.Id,
            Name = request.Name,
            LegalName = request.LegalName,
            SwiftBic = request.SwiftBic,
            HeadquartersCountry = request.HeadquartersCountry,
            Website = request.Website,
        };
    }

    public IEnumerable<ValidationResult> Validate(
        ValidationContext validationContext)
    {
        // TODO: Add custom business validation rules here.

        yield break;
    }
}
