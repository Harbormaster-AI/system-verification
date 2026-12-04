
using System.ComponentModel.DataAnnotations;
using System.Collections.Generic;
using demo.Contracts;

namespace demo.Domain;

public class BankingProduct : IValidatableObject
{
    public Guid Id { get; set; } = Guid.NewGuid();

    [Required]
    [Length(0, int.MaxValue)]
    public required virtual long BankingproductId { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string ProductCode { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string Name { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string Description { get; set; }
    [Length(0, int.MaxValue)]
    public virtual Bank? Bank { get; set; }
    [Length(0, int.MaxValue)]
    public virtual ICollection<Account> Accounts { get; set; } = new List<Account>();
    [Length(0, int.MaxValue)]
    public virtual ICollection<LoanAccount> LoanAccounts { get; set; } = new List<LoanAccount>();
    [Length(0, int.MaxValue)]
    public virtual ICollection<PaymentCard> PaymentCards { get; set; } = new List<PaymentCard>();
    [Length(0, int.MaxValue)]
    public virtual ProductCategory? ProductCategory { get; set; }

    public static BankingProduct FromRequest(BankingProductRequest request)
    {
        return new BankingProduct
        {
            Id = request.Id,
            ProductCode = request.ProductCode,
            Name = request.Name,
            Description = request.Description,
            ProductCategory = request.ProductCategory,
        };
    }

    public IEnumerable<ValidationResult> Validate(
        ValidationContext validationContext)
    {
        // TODO: Add custom business validation rules here.

        yield break;
    }
}
