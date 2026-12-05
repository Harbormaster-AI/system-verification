
using System.ComponentModel.DataAnnotations;
using System.Collections.Generic;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Domain;

public class Certification : IValidatableObject
{
    public Guid Id { get; set; } = Guid.NewGuid();

    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string Name { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string IssuedBy { get; set; }
    [Required]
    public required virtual DateOnly IssueDate { get; set; }
    [Required]
    public required virtual DateOnly ExpirationDate { get; set; }
    public virtual Resume? Resume { get; set; }

    public static Certification FromRequest(CertificationRequest request)
    {
        return new Certification
        {
            Id = request.Id,
            Name = request.Name,
            IssuedBy = request.IssuedBy,
            IssueDate = request.IssueDate,
            ExpirationDate = request.ExpirationDate,
        };
    }

    public IEnumerable<ValidationResult> Validate(
        ValidationContext validationContext)
    {
        // TODO: Add custom business validation rules here.

        yield break;
    }
}
