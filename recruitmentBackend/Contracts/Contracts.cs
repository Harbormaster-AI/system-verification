/*
* A standard contract for the exchange of payloads for the RESTful APIs
*/
using System.ComponentModel.DataAnnotations;
using System.Collections.Generic;

using recruitmentBackend.Domain;

namespace recruitmentBackend.Contracts;

public class IdentifierRequest
{
    public Guid Id { get; set; }
}

public class AssociationRequest
{
    public Guid ParentId { get; set; }
    public Guid ChildId { get; set; }
}

public class MultipleAssociationRequest
{
    public Guid ParentId { get; set; }
    public List<Guid> ChildIds { get; set; } = new();
}

public class OrganizationRequest
{
    public Guid Id { get; set; } = Guid.NewGuid();
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string Name { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string LegalName { get; set; }
    [Required]
    public required virtual URL Website { get; set; }
    [Required]
    public required virtual Address Headquarters { get; set; }
}

public class OrganizationResponse : OrganizationRequest
{
    public static OrganizationResponse FromModel(Organization model)
    {
        return new OrganizationResponse
        {
            Id = model.Id,
            Name = model.Name,
            LegalName = model.LegalName,
            Website = model.Website,
            Headquarters = model.Headquarters,
        };
    }
}

public class DepartmentRequest
{
    public Guid Id { get; set; } = Guid.NewGuid();
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string Name { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string Code { get; set; }
}

public class DepartmentResponse : DepartmentRequest
{
    public static DepartmentResponse FromModel(Department model)
    {
        return new DepartmentResponse
        {
            Id = model.Id,
            Name = model.Name,
            Code = model.Code,
        };
    }
}

public class RecruiterRequest
{
    public Guid Id { get; set; } = Guid.NewGuid();
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string FirstName { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string LastName { get; set; }
    [Required]
    public required virtual EmailAddress Email { get; set; }
    [Required]
    public required virtual PhoneNumber Phone { get; set; }
    public virtual SeniorityLevel? Seniority { get; set; }
}

public class RecruiterResponse : RecruiterRequest
{
    public static RecruiterResponse FromModel(Recruiter model)
    {
        return new RecruiterResponse
        {
            Id = model.Id,
            FirstName = model.FirstName,
            LastName = model.LastName,
            Email = model.Email,
            Phone = model.Phone,
            Seniority = model.Seniority,
        };
    }
}

public class HiringManagerRequest
{
    public Guid Id { get; set; } = Guid.NewGuid();
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string FirstName { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string LastName { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string Title { get; set; }
    [Required]
    public required virtual EmailAddress Email { get; set; }
    [Required]
    public required virtual PhoneNumber Phone { get; set; }
}

public class HiringManagerResponse : HiringManagerRequest
{
    public static HiringManagerResponse FromModel(HiringManager model)
    {
        return new HiringManagerResponse
        {
            Id = model.Id,
            FirstName = model.FirstName,
            LastName = model.LastName,
            Title = model.Title,
            Email = model.Email,
            Phone = model.Phone,
        };
    }
}

public class EmployeeRequest
{
    public Guid Id { get; set; } = Guid.NewGuid();
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string FirstName { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string LastName { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string Title { get; set; }
    [Required]
    public required virtual EmailAddress Email { get; set; }
}

public class EmployeeResponse : EmployeeRequest
{
    public static EmployeeResponse FromModel(Employee model)
    {
        return new EmployeeResponse
        {
            Id = model.Id,
            FirstName = model.FirstName,
            LastName = model.LastName,
            Title = model.Title,
            Email = model.Email,
        };
    }
}

public class AgencyRequest
{
    public Guid Id { get; set; } = Guid.NewGuid();
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string Name { get; set; }
    [Required]
    public required virtual URL Website { get; set; }
    public virtual AgencyType? AgencyType { get; set; }
}

public class AgencyResponse : AgencyRequest
{
    public static AgencyResponse FromModel(Agency model)
    {
        return new AgencyResponse
        {
            Id = model.Id,
            Name = model.Name,
            Website = model.Website,
            AgencyType = model.AgencyType,
        };
    }
}

public class AgencyRecruiterRequest
{
    public Guid Id { get; set; } = Guid.NewGuid();
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string FirstName { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string LastName { get; set; }
    [Required]
    public required virtual EmailAddress Email { get; set; }
    [Required]
    public required virtual PhoneNumber Phone { get; set; }
}

public class AgencyRecruiterResponse : AgencyRecruiterRequest
{
    public static AgencyRecruiterResponse FromModel(AgencyRecruiter model)
    {
        return new AgencyRecruiterResponse
        {
            Id = model.Id,
            FirstName = model.FirstName,
            LastName = model.LastName,
            Email = model.Email,
            Phone = model.Phone,
        };
    }
}

public class VendorAgreementRequest
{
    public Guid Id { get; set; } = Guid.NewGuid();
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string AgreementNumber { get; set; }
    [Required]
    public required virtual DateRange ActivePeriod { get; set; }
    [Required]
    public required virtual URL TermsUrl { get; set; }
}

public class VendorAgreementResponse : VendorAgreementRequest
{
    public static VendorAgreementResponse FromModel(VendorAgreement model)
    {
        return new VendorAgreementResponse
        {
            Id = model.Id,
            AgreementNumber = model.AgreementNumber,
            ActivePeriod = model.ActivePeriod,
            TermsUrl = model.TermsUrl,
        };
    }
}

public class SourcingChannelRequest
{
    public Guid Id { get; set; } = Guid.NewGuid();
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string Name { get; set; }
    public virtual ChannelType? ChannelType { get; set; }
}

public class SourcingChannelResponse : SourcingChannelRequest
{
    public static SourcingChannelResponse FromModel(SourcingChannel model)
    {
        return new SourcingChannelResponse
        {
            Id = model.Id,
            Name = model.Name,
            ChannelType = model.ChannelType,
        };
    }
}

public class JobRequisitionRequest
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
    public virtual EmploymentType? EmploymentType { get; set; }
    public virtual WorkArrangement? WorkArrangement { get; set; }
    public virtual SeniorityLevel? Seniority { get; set; }
    public virtual RequisitionStatus? Status { get; set; }
}

public class JobRequisitionResponse : JobRequisitionRequest
{
    public static JobRequisitionResponse FromModel(JobRequisition model)
    {
        return new JobRequisitionResponse
        {
            Id = model.Id,
            RequisitionNumber = model.RequisitionNumber,
            Title = model.Title,
            Description = model.Description,
            Headcount = model.Headcount,
            Location = model.Location,
            Compensation = model.Compensation,
            TargetStartDate = model.TargetStartDate,
            EmploymentType = model.EmploymentType,
            WorkArrangement = model.WorkArrangement,
            Seniority = model.Seniority,
            Status = model.Status,
        };
    }
}

public class JobPostingRequest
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
    public virtual PostingStatus? Status { get; set; }
}

public class JobPostingResponse : JobPostingRequest
{
    public static JobPostingResponse FromModel(JobPosting model)
    {
        return new JobPostingResponse
        {
            Id = model.Id,
            PostingId = model.PostingId,
            Title = model.Title,
            Description = model.Description,
            ExternalUrl = model.ExternalUrl,
            PostedDate = model.PostedDate,
            ClosedDate = model.ClosedDate,
            Status = model.Status,
        };
    }
}

public class CandidateRequest
{
    public Guid Id { get; set; } = Guid.NewGuid();
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string FirstName { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string LastName { get; set; }
    [Required]
    public required virtual EmailAddress Email { get; set; }
    [Required]
    public required virtual PhoneNumber Phone { get; set; }
    [Required]
    public required virtual Address Location { get; set; }
    [Required]
    public required virtual URL Linkedin { get; set; }
    public virtual WorkAuthorizationStatus? WorkAuthorization { get; set; }
    public virtual RelocationPreference? RelocationPreference { get; set; }
}

public class CandidateResponse : CandidateRequest
{
    public static CandidateResponse FromModel(Candidate model)
    {
        return new CandidateResponse
        {
            Id = model.Id,
            FirstName = model.FirstName,
            LastName = model.LastName,
            Email = model.Email,
            Phone = model.Phone,
            Location = model.Location,
            Linkedin = model.Linkedin,
            WorkAuthorization = model.WorkAuthorization,
            RelocationPreference = model.RelocationPreference,
        };
    }
}

public class ResumeRequest
{
    public Guid Id { get; set; } = Guid.NewGuid();
    [Required]
    public required virtual URL FileUrl { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string Summary { get; set; }
    [Required]
    public required virtual DateOnly LastUpdated { get; set; }
}

public class ResumeResponse : ResumeRequest
{
    public static ResumeResponse FromModel(Resume model)
    {
        return new ResumeResponse
        {
            Id = model.Id,
            FileUrl = model.FileUrl,
            Summary = model.Summary,
            LastUpdated = model.LastUpdated,
        };
    }
}

public class WorkExperienceRequest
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
    public virtual EmploymentType? EmploymentType { get; set; }
}

public class WorkExperienceResponse : WorkExperienceRequest
{
    public static WorkExperienceResponse FromModel(WorkExperience model)
    {
        return new WorkExperienceResponse
        {
            Id = model.Id,
            CompanyName = model.CompanyName,
            JobTitle = model.JobTitle,
            StartDate = model.StartDate,
            EndDate = model.EndDate,
            Description = model.Description,
            EmploymentType = model.EmploymentType,
        };
    }
}

public class EducationRequest
{
    public Guid Id { get; set; } = Guid.NewGuid();
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string SchoolName { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string FieldOfStudy { get; set; }
    [Required]
    public required virtual DateOnly GraduationDate { get; set; }
    public virtual DegreeType? Degree { get; set; }
}

public class EducationResponse : EducationRequest
{
    public static EducationResponse FromModel(Education model)
    {
        return new EducationResponse
        {
            Id = model.Id,
            SchoolName = model.SchoolName,
            FieldOfStudy = model.FieldOfStudy,
            GraduationDate = model.GraduationDate,
            Degree = model.Degree,
        };
    }
}

public class CertificationRequest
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
}

public class CertificationResponse : CertificationRequest
{
    public static CertificationResponse FromModel(Certification model)
    {
        return new CertificationResponse
        {
            Id = model.Id,
            Name = model.Name,
            IssuedBy = model.IssuedBy,
            IssueDate = model.IssueDate,
            ExpirationDate = model.ExpirationDate,
        };
    }
}

public class SkillRequest
{
    public Guid Id { get; set; } = Guid.NewGuid();
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string Name { get; set; }
    public virtual SkillCategory? Category { get; set; }
}

public class SkillResponse : SkillRequest
{
    public static SkillResponse FromModel(Skill model)
    {
        return new SkillResponse
        {
            Id = model.Id,
            Name = model.Name,
            Category = model.Category,
        };
    }
}

public class ApplicationRequest
{
    public Guid Id { get; set; } = Guid.NewGuid();
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string ApplicationNumber { get; set; }
    [Required]
    public required virtual DateOnly SubmittedDate { get; set; }
    public virtual ApplicationStatus? Status { get; set; }
    public virtual CandidateSource? Source { get; set; }
    public virtual PipelineStage? CurrentStage { get; set; }
}

public class ApplicationResponse : ApplicationRequest
{
    public static ApplicationResponse FromModel(Application model)
    {
        return new ApplicationResponse
        {
            Id = model.Id,
            ApplicationNumber = model.ApplicationNumber,
            SubmittedDate = model.SubmittedDate,
            Status = model.Status,
            Source = model.Source,
            CurrentStage = model.CurrentStage,
        };
    }
}

public class ApplicationStageHistoryRequest
{
    public Guid Id { get; set; } = Guid.NewGuid();
    [Required]
    public required virtual DateOnly ChangedAt { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string Notes { get; set; }
    public virtual PipelineStage? Stage { get; set; }
}

public class ApplicationStageHistoryResponse : ApplicationStageHistoryRequest
{
    public static ApplicationStageHistoryResponse FromModel(ApplicationStageHistory model)
    {
        return new ApplicationStageHistoryResponse
        {
            Id = model.Id,
            ChangedAt = model.ChangedAt,
            Notes = model.Notes,
            Stage = model.Stage,
        };
    }
}

public class InterviewRequest
{
    public Guid Id { get; set; } = Guid.NewGuid();
    [Required]
    public required virtual DateOnly InterviewDate { get; set; }
    [Required]
    public required virtual TimeSpan Duration { get; set; }
    public virtual InterviewType? InterviewType { get; set; }
    public virtual InterviewMode? Mode { get; set; }
    public virtual InterviewOutcome? Outcome { get; set; }
}

public class InterviewResponse : InterviewRequest
{
    public static InterviewResponse FromModel(Interview model)
    {
        return new InterviewResponse
        {
            Id = model.Id,
            InterviewDate = model.InterviewDate,
            Duration = model.Duration,
            InterviewType = model.InterviewType,
            Mode = model.Mode,
            Outcome = model.Outcome,
        };
    }
}

public class InterviewFeedbackRequest
{
    public Guid Id { get; set; } = Guid.NewGuid();
    [Required]
    public required virtual int Rating { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string Comments { get; set; }
    [Required]
    public required virtual DateOnly SubmittedAt { get; set; }
    public virtual FeedbackRecommendation? Recommendation { get; set; }
}

public class InterviewFeedbackResponse : InterviewFeedbackRequest
{
    public static InterviewFeedbackResponse FromModel(InterviewFeedback model)
    {
        return new InterviewFeedbackResponse
        {
            Id = model.Id,
            Rating = model.Rating,
            Comments = model.Comments,
            SubmittedAt = model.SubmittedAt,
            Recommendation = model.Recommendation,
        };
    }
}

public class AssessmentRequest
{
    public Guid Id { get; set; } = Guid.NewGuid();
    [Required]
    public required virtual decimal Score { get; set; }
    [Required]
    public required virtual DateOnly TakenAt { get; set; }
    public virtual AssessmentType? AssessmentType { get; set; }
    public virtual AssessmentStatus? Status { get; set; }
}

public class AssessmentResponse : AssessmentRequest
{
    public static AssessmentResponse FromModel(Assessment model)
    {
        return new AssessmentResponse
        {
            Id = model.Id,
            Score = model.Score,
            TakenAt = model.TakenAt,
            AssessmentType = model.AssessmentType,
            Status = model.Status,
        };
    }
}

public class OfferRequest
{
    public Guid Id { get; set; } = Guid.NewGuid();
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string OfferNumber { get; set; }
    [Required]
    public required virtual Money BaseSalary { get; set; }
    [Required]
    public required virtual Percentage BonusTarget { get; set; }
    [Required]
    public required virtual Money EquityGrant { get; set; }
    [Required]
    public required virtual DateOnly StartDate { get; set; }
    [Required]
    public required virtual DateOnly ExpirationDate { get; set; }
    public virtual OfferStatus? Status { get; set; }
    public virtual ContractType? ContractType { get; set; }
}

public class OfferResponse : OfferRequest
{
    public static OfferResponse FromModel(Offer model)
    {
        return new OfferResponse
        {
            Id = model.Id,
            OfferNumber = model.OfferNumber,
            BaseSalary = model.BaseSalary,
            BonusTarget = model.BonusTarget,
            EquityGrant = model.EquityGrant,
            StartDate = model.StartDate,
            ExpirationDate = model.ExpirationDate,
            Status = model.Status,
            ContractType = model.ContractType,
        };
    }
}

public class OfferApprovalRequest
{
    public Guid Id { get; set; } = Guid.NewGuid();
    [Required]
    public required virtual DateOnly DecidedAt { get; set; }
    public virtual ApprovalStatus? Status { get; set; }
}

public class OfferApprovalResponse : OfferApprovalRequest
{
    public static OfferApprovalResponse FromModel(OfferApproval model)
    {
        return new OfferApprovalResponse
        {
            Id = model.Id,
            DecidedAt = model.DecidedAt,
            Status = model.Status,
        };
    }
}

public class BackgroundCheckRequest
{
    public Guid Id { get; set; } = Guid.NewGuid();
    [Required]
    public required virtual DateOnly RequestedAt { get; set; }
    [Required]
    public required virtual DateOnly CompletedAt { get; set; }
    [Required]
    public required virtual URL ReportUrl { get; set; }
    public virtual BackgroundCheckType? CheckType { get; set; }
    public virtual BackgroundCheckStatus? Status { get; set; }
}

public class BackgroundCheckResponse : BackgroundCheckRequest
{
    public static BackgroundCheckResponse FromModel(BackgroundCheck model)
    {
        return new BackgroundCheckResponse
        {
            Id = model.Id,
            RequestedAt = model.RequestedAt,
            CompletedAt = model.CompletedAt,
            ReportUrl = model.ReportUrl,
            CheckType = model.CheckType,
            Status = model.Status,
        };
    }
}

public class ReferralRequest
{
    public Guid Id { get; set; } = Guid.NewGuid();
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string ReferralCode { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string Relationship { get; set; }
    [Required]
    public required virtual bool BonusEligible { get; set; }
}

public class ReferralResponse : ReferralRequest
{
    public static ReferralResponse FromModel(Referral model)
    {
        return new ReferralResponse
        {
            Id = model.Id,
            ReferralCode = model.ReferralCode,
            Relationship = model.Relationship,
            BonusEligible = model.BonusEligible,
        };
    }
}

public class CommunicationRequest
{
    public Guid Id { get; set; } = Guid.NewGuid();
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string Subject { get; set; }
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string Message { get; set; }
    [Required]
    public required virtual DateOnly SentAt { get; set; }
    public virtual CommunicationChannel? Channel { get; set; }
    public virtual CommunicationDirection? Direction { get; set; }
}

public class CommunicationResponse : CommunicationRequest
{
    public static CommunicationResponse FromModel(Communication model)
    {
        return new CommunicationResponse
        {
            Id = model.Id,
            Subject = model.Subject,
            Message = model.Message,
            SentAt = model.SentAt,
            Channel = model.Channel,
            Direction = model.Direction,
        };
    }
}

public class EmploymentRequest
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
    public virtual EmploymentType? EmploymentType { get; set; }
}

public class EmploymentResponse : EmploymentRequest
{
    public static EmploymentResponse FromModel(Employment model)
    {
        return new EmploymentResponse
        {
            Id = model.Id,
            EmployeeNumber = model.EmployeeNumber,
            JobTitle = model.JobTitle,
            StartDate = model.StartDate,
            EndDate = model.EndDate,
            EmploymentType = model.EmploymentType,
        };
    }
}

public class OnboardingTaskRequest
{
    public Guid Id { get; set; } = Guid.NewGuid();
    [Required]
    [Length(0, int.MaxValue)]
    public required virtual string TaskName { get; set; }
    [Required]
    public required virtual DateOnly DueDate { get; set; }
    [Required]
    public required virtual bool Completed { get; set; }
}

public class OnboardingTaskResponse : OnboardingTaskRequest
{
    public static OnboardingTaskResponse FromModel(OnboardingTask model)
    {
        return new OnboardingTaskResponse
        {
            Id = model.Id,
            TaskName = model.TaskName,
            DueDate = model.DueDate,
            Completed = model.Completed,
        };
    }
}

