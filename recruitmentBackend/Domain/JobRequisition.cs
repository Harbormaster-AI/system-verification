
using System.ComponentModel.DataAnnotations;
using System.Collections.Generic;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Domain;

public class JobRequisition : IValidatableObject
{
    public Guid Id { get; set; } = Guid.NewGuid();

    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string RequisitionNumber { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string Title { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string Description { get; set; }
    [Required]
    public required virtual int Headcount { get; set; }
    [Required]
    public required virtual Address Location { get; set; }
    [Required]
    public required virtual CompensationRange Compensation { get; set; }
    [Required]
    public required virtual DateOnly TargetStartDate { get; set; }
    public virtual Organization? Organization { get; set; }
    public virtual Department? Department { get; set; }
    public virtual HiringManager? HiringManager { get; set; }
    public virtual Recruiter? Recruiter { get; set; }
    public virtual ICollection<JobPosting> JobPostings { get; set; } = new List<JobPosting>();
    public virtual ICollection<Application> Applications { get; set; } = new List<Application>();
    public virtual EmploymentType? EmploymentType { get; set; }
    public virtual WorkArrangement? WorkArrangement { get; set; }
    public virtual SeniorityLevel? Seniority { get; set; }
    public virtual RequisitionStatus? Status { get; set; }

    public static JobRequisition FromRequest(JobRequisitionRequest request)
    {
        return new JobRequisition
        {
            Id = request.Id,
            RequisitionNumber = request.RequisitionNumber,
            Title = request.Title,
            Description = request.Description,
            Headcount = request.Headcount,
            Location = request.Location,
            Compensation = request.Compensation,
            TargetStartDate = request.TargetStartDate,
            EmploymentType = request.EmploymentType,
            WorkArrangement = request.WorkArrangement,
            Seniority = request.Seniority,
            Status = request.Status,
        };
    }

    public IEnumerable<ValidationResult> Validate(
        ValidationContext validationContext)
    {
        // TODO: Add custom business validation rules here.

        yield break;
    }
}
