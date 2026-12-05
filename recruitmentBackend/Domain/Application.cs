
using System.ComponentModel.DataAnnotations;
using System.Collections.Generic;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Domain;

public class Application : IValidatableObject
{
    public Guid Id { get; set; } = Guid.NewGuid();

    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string ApplicationNumber { get; set; }
    [Required]
    public required virtual DateOnly SubmittedDate { get; set; }
    public virtual Candidate? Candidate { get; set; }
    public virtual JobRequisition? Requisition { get; set; }
    public virtual JobPosting? JobPosting { get; set; }
    public virtual Recruiter? Recruiter { get; set; }
    public virtual AgencyRecruiter? AgencyRecruiter { get; set; }
    public virtual Resume? Resume { get; set; }
    public virtual ICollection<Interview> Interviews { get; set; } = new List<Interview>();
    public virtual ICollection<Assessment> Assessments { get; set; } = new List<Assessment>();
    public virtual Offer? Offer { get; set; }
    public virtual ICollection<BackgroundCheck> BackgroundChecks { get; set; } = new List<BackgroundCheck>();
    public virtual ICollection<ApplicationStageHistory> StageHistory { get; set; } = new List<ApplicationStageHistory>();
    public virtual ICollection<Communication> Communications { get; set; } = new List<Communication>();
    public virtual ApplicationStatus? Status { get; set; }
    public virtual CandidateSource? Source { get; set; }
    public virtual PipelineStage? CurrentStage { get; set; }

    public static Application FromRequest(ApplicationRequest request)
    {
        return new Application
        {
            Id = request.Id,
            ApplicationNumber = request.ApplicationNumber,
            SubmittedDate = request.SubmittedDate,
            Status = request.Status,
            Source = request.Source,
            CurrentStage = request.CurrentStage,
        };
    }

    public IEnumerable<ValidationResult> Validate(
        ValidationContext validationContext)
    {
        // TODO: Add custom business validation rules here.

        yield break;
    }
}
