
using System.ComponentModel.DataAnnotations;
using System.Collections.Generic;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Domain;

public class VendorAgreement : IValidatableObject
{
    public Guid Id { get; set; } = Guid.NewGuid();

    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string AgreementNumber { get; set; }
    [Required]
    public required virtual DateRange ActivePeriod { get; set; }
    [Required]
    public required virtual URL TermsUrl { get; set; }
    public virtual Organization? Organization { get; set; }
    public virtual Agency? Agency { get; set; }

    public static VendorAgreement FromRequest(VendorAgreementRequest request)
    {
        return new VendorAgreement
        {
            Id = request.Id,
            AgreementNumber = request.AgreementNumber,
            ActivePeriod = request.ActivePeriod,
            TermsUrl = request.TermsUrl,
        };
    }

    public IEnumerable<ValidationResult> Validate(
        ValidationContext validationContext)
    {
        // TODO: Add custom business validation rules here.

        yield break;
    }
}
