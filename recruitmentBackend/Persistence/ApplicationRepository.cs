
using recruitmentBackend.Contracts;
using recruitmentBackend.Domain;

using Microsoft.EntityFrameworkCore;

namespace recruitmentBackend.Persistence;

public class ApplicationRepository : IApplicationRepository
{
    private readonly ApplicationDbContext _db;

    public ApplicationRepository(ApplicationDbContext db)
    {
        _db = db;
    }

    public async Task<Application?> GetByIdAsync(Guid id, CancellationToken cancellationToken)
    {
        return await _db.Applications
            .Include(x => x.Candidate)
            .Include(x => x.Requisition)
            .Include(x => x.JobPosting)
            .Include(x => x.Recruiter)
            .Include(x => x.AgencyRecruiter)
            .Include(x => x.Resume)
            .Include(x => x.Offer)
            .FirstOrDefaultAsync(x => x.Id == id, cancellationToken);
    }

    public async Task<IReadOnlyList<Application>> GetAllAsync(CancellationToken cancellationToken)
    {
        return await _db.Applications
            .AsNoTracking()
            .Include(x => x.Candidate)
            .Include(x => x.Requisition)
            .Include(x => x.JobPosting)
            .Include(x => x.Recruiter)
            .Include(x => x.AgencyRecruiter)
            .Include(x => x.Resume)
            .Include(x => x.Offer)
            .ToListAsync(cancellationToken);
    }

    public async Task AddAsync(Application application, CancellationToken cancellationToken)
    {
        _db.Applications.Add(application);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task UpdateAsync(Application application, CancellationToken cancellationToken)
    {
        _db.Applications.Update(application);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task DeleteAsync(Application application, CancellationToken cancellationToken)
    {
        _db.Applications.Remove(application);
        await _db.SaveChangesAsync(cancellationToken);
    }


    public async Task AddToInterviewsAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.Interviews
            .Where(interview =>
                request.ChildIds.Contains(interview.Id))
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    interview =>
                        EF.Property<Guid?>(
                            interview,
                            "OnboardingTask_Id"),
                    request.ParentId));
    }

    public async Task RemoveFromInterviewsAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.Interviews
            .Where(interview =>
                request.ChildIds.Contains(interview.Id) &&
                EF.Property<Guid?>(
                    interview,
                    "OnboardingTask_Id") == request.ParentId)
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    interview =>
                        EF.Property<Guid?>(
                            interview,
                            "OnboardingTask_Id"),
                    (Guid?)null));
    }


    public async Task AddToAssessmentsAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.Assessments
            .Where(assessment =>
                request.ChildIds.Contains(assessment.Id))
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    assessment =>
                        EF.Property<Guid?>(
                            assessment,
                            "OnboardingTask_Id"),
                    request.ParentId));
    }

    public async Task RemoveFromAssessmentsAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.Assessments
            .Where(assessment =>
                request.ChildIds.Contains(assessment.Id) &&
                EF.Property<Guid?>(
                    assessment,
                    "OnboardingTask_Id") == request.ParentId)
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    assessment =>
                        EF.Property<Guid?>(
                            assessment,
                            "OnboardingTask_Id"),
                    (Guid?)null));
    }


    public async Task AddToBackgroundChecksAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.BackgroundChecks
            .Where(backgroundCheck =>
                request.ChildIds.Contains(backgroundCheck.Id))
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    backgroundCheck =>
                        EF.Property<Guid?>(
                            backgroundCheck,
                            "OnboardingTask_Id"),
                    request.ParentId));
    }

    public async Task RemoveFromBackgroundChecksAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.BackgroundChecks
            .Where(backgroundCheck =>
                request.ChildIds.Contains(backgroundCheck.Id) &&
                EF.Property<Guid?>(
                    backgroundCheck,
                    "OnboardingTask_Id") == request.ParentId)
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    backgroundCheck =>
                        EF.Property<Guid?>(
                            backgroundCheck,
                            "OnboardingTask_Id"),
                    (Guid?)null));
    }


    public async Task AddToStageHistoryAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.ApplicationStageHistorys
            .Where(applicationStageHistory =>
                request.ChildIds.Contains(applicationStageHistory.Id))
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    applicationStageHistory =>
                        EF.Property<Guid?>(
                            applicationStageHistory,
                            "OnboardingTask_Id"),
                    request.ParentId));
    }

    public async Task RemoveFromStageHistoryAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.ApplicationStageHistorys
            .Where(applicationStageHistory =>
                request.ChildIds.Contains(applicationStageHistory.Id) &&
                EF.Property<Guid?>(
                    applicationStageHistory,
                    "OnboardingTask_Id") == request.ParentId)
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    applicationStageHistory =>
                        EF.Property<Guid?>(
                            applicationStageHistory,
                            "OnboardingTask_Id"),
                    (Guid?)null));
    }


    public async Task AddToCommunicationsAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.Communications
            .Where(communication =>
                request.ChildIds.Contains(communication.Id))
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    communication =>
                        EF.Property<Guid?>(
                            communication,
                            "OnboardingTask_Id"),
                    request.ParentId));
    }

    public async Task RemoveFromCommunicationsAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.Communications
            .Where(communication =>
                request.ChildIds.Contains(communication.Id) &&
                EF.Property<Guid?>(
                    communication,
                    "OnboardingTask_Id") == request.ParentId)
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    communication =>
                        EF.Property<Guid?>(
                            communication,
                            "OnboardingTask_Id"),
                    (Guid?)null));
    }

}
