
using recruitmentBackend.Contracts;
using recruitmentBackend.Domain;

using Microsoft.EntityFrameworkCore;

namespace recruitmentBackend.Persistence;

public class JobRequisitionRepository : IJobRequisitionRepository
{
    private readonly ApplicationDbContext _db;

    public JobRequisitionRepository(ApplicationDbContext db)
    {
        _db = db;
    }

    public async Task<JobRequisition?> GetByIdAsync(Guid id, CancellationToken cancellationToken)
    {
        return await _db.JobRequisitions
            .Include(x => x.Organization)
            .Include(x => x.Department)
            .Include(x => x.HiringManager)
            .Include(x => x.Recruiter)
            .FirstOrDefaultAsync(x => x.Id == id, cancellationToken);
    }

    public async Task<IReadOnlyList<JobRequisition>> GetAllAsync(CancellationToken cancellationToken)
    {
        return await _db.JobRequisitions
            .AsNoTracking()
            .Include(x => x.Organization)
            .Include(x => x.Department)
            .Include(x => x.HiringManager)
            .Include(x => x.Recruiter)
            .ToListAsync(cancellationToken);
    }

    public async Task AddAsync(JobRequisition jobRequisition, CancellationToken cancellationToken)
    {
        _db.JobRequisitions.Add(jobRequisition);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task UpdateAsync(JobRequisition jobRequisition, CancellationToken cancellationToken)
    {
        _db.JobRequisitions.Update(jobRequisition);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task DeleteAsync(JobRequisition jobRequisition, CancellationToken cancellationToken)
    {
        _db.JobRequisitions.Remove(jobRequisition);
        await _db.SaveChangesAsync(cancellationToken);
    }


    public async Task AddToJobPostingsAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.JobPostings
            .Where(jobPosting =>
                request.ChildIds.Contains(jobPosting.Id))
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    jobPosting =>
                        EF.Property<Guid?>(
                            jobPosting,
                            "OnboardingTask_Id"),
                    request.ParentId));
    }

    public async Task RemoveFromJobPostingsAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.JobPostings
            .Where(jobPosting =>
                request.ChildIds.Contains(jobPosting.Id) &&
                EF.Property<Guid?>(
                    jobPosting,
                    "OnboardingTask_Id") == request.ParentId)
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    jobPosting =>
                        EF.Property<Guid?>(
                            jobPosting,
                            "OnboardingTask_Id"),
                    (Guid?)null));
    }


    public async Task AddToApplicationsAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.Applications
            .Where(application =>
                request.ChildIds.Contains(application.Id))
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    application =>
                        EF.Property<Guid?>(
                            application,
                            "OnboardingTask_Id"),
                    request.ParentId));
    }

    public async Task RemoveFromApplicationsAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.Applications
            .Where(application =>
                request.ChildIds.Contains(application.Id) &&
                EF.Property<Guid?>(
                    application,
                    "OnboardingTask_Id") == request.ParentId)
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    application =>
                        EF.Property<Guid?>(
                            application,
                            "OnboardingTask_Id"),
                    (Guid?)null));
    }

}
