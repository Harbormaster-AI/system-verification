
using System.ComponentModel.DataAnnotations;
using System.Collections.Generic;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Domain;

public class WorkExperience : IValidatableObject
{
    public Guid Id { get; set; } = Guid.NewGuid();

    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string CompanyName { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string JobTitle { get; set; }
    [Required]
    public required virtual DateOnly StartDate { get; set; }
    [Required]
    public required virtual DateOnly EndDate { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string Description { get; set; }
    public virtual Resume? Resume { get; set; }
    public virtual EmploymentType? EmploymentType { get; set; }

    public static WorkExperience FromRequest(WorkExperienceRequest request)
    {
        return new WorkExperience
        {
            Id = request.Id,
            CompanyName = request.CompanyName,
            JobTitle = request.JobTitle,
            StartDate = request.StartDate,
            EndDate = request.EndDate,
            Description = request.Description,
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
