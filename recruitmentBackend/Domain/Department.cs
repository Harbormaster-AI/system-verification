
using System.ComponentModel.DataAnnotations;
using System.Collections.Generic;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Domain;

public class Department : IValidatableObject
{
    public Guid Id { get; set; } = Guid.NewGuid();

    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string Name { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string Code { get; set; }
    public virtual Organization? Organization { get; set; }
    public virtual ICollection<HiringManager> HiringManagers { get; set; } = new List<HiringManager>();
    public virtual ICollection<Recruiter> Recruiters { get; set; } = new List<Recruiter>();
    public virtual ICollection<Employee> Employees { get; set; } = new List<Employee>();
    public virtual ICollection<JobRequisition> JobRequisitions { get; set; } = new List<JobRequisition>();

    public static Department FromRequest(DepartmentRequest request)
    {
        return new Department
        {
            Id = request.Id,
            Name = request.Name,
            Code = request.Code,
        };
    }

    public IEnumerable<ValidationResult> Validate(
        ValidationContext validationContext)
    {
        // TODO: Add custom business validation rules here.

        yield break;
    }
}
