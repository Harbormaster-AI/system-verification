
using System.ComponentModel.DataAnnotations;
using System.Collections.Generic;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Domain;

public class Employment : IValidatableObject
{
    public Guid Id { get; set; } = Guid.NewGuid();

    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string EmployeeNumber { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string JobTitle { get; set; }
    [Required]
    public required virtual DateOnly StartDate { get; set; }
    [Required]
    public required virtual DateOnly EndDate { get; set; }
    public virtual Offer? Offer { get; set; }
    public virtual Candidate? Candidate { get; set; }
    public virtual Organization? Organization { get; set; }
    public virtual Department? Department { get; set; }
    public virtual EmploymentType? EmploymentType { get; set; }

    public static Employment FromRequest(EmploymentRequest request)
    {
        return new Employment
        {
            Id = request.Id,
            EmployeeNumber = request.EmployeeNumber,
            JobTitle = request.JobTitle,
            StartDate = request.StartDate,
            EndDate = request.EndDate,
            EmploymentType = request.EmploymentType,
        };
    }

    public IEnumerable<ValidationResult> Validate(
        ValidationContext validationContext)
    {
        // TODO: Add custom business validation rules here.

        yield break;
    }
}
