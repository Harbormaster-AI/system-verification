
using System.ComponentModel.DataAnnotations;
using System.Collections.Generic;
using recruitmentBackend.Contracts;

namespace recruitmentBackend.Domain;

public class JobPosting : IValidatableObject
{
    public Guid Id { get; set; } = Guid.NewGuid();

    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string PostingId { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string Title { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string Description { get; set; }
    [Required]
    public required virtual URL ExternalUrl { get; set; }
    [Required]
    public required virtual DateOnly PostedDate { get; set; }
    [Required]
    public required virtual DateOnly ClosedDate { get; set; }
    public virtual JobRequisition? Requisition { get; set; }
    public virtual ICollection<SourcingChannel> Channels { get; set; } = new List<SourcingChannel>();
    public virtual ICollection<Application> Applications { get; set; } = new List<Application>();
    public virtual PostingStatus? Status { get; set; }

    public static JobPosting FromRequest(JobPostingRequest request)
    {
        return new JobPosting
        {
            Id = request.Id,
            PostingId = request.PostingId,
            Title = request.Title,
            Description = request.Description,
            ExternalUrl = request.ExternalUrl,
            PostedDate = request.PostedDate,
            ClosedDate = request.ClosedDate,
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
