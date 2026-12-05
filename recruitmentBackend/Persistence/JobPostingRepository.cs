
using recruitmentBackend.Contracts;
using recruitmentBackend.Domain;

using Microsoft.EntityFrameworkCore;

namespace recruitmentBackend.Persistence;

public class JobPostingRepository : IJobPostingRepository
{
    private readonly ApplicationDbContext _db;

    public JobPostingRepository(ApplicationDbContext db)
    {
        _db = db;
    }

    public async Task<JobPosting?> GetByIdAsync(Guid id, CancellationToken cancellationToken)
    {
        return await _db.JobPostings
            .Include(x => x.Requisition)
            .FirstOrDefaultAsync(x => x.Id == id, cancellationToken);
    }

    public async Task<IReadOnlyList<JobPosting>> GetAllAsync(CancellationToken cancellationToken)
    {
        return await _db.JobPostings
            .AsNoTracking()
            .Include(x => x.Requisition)
            .ToListAsync(cancellationToken);
    }

    public async Task AddAsync(JobPosting jobPosting, CancellationToken cancellationToken)
    {
        _db.JobPostings.Add(jobPosting);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task UpdateAsync(JobPosting jobPosting, CancellationToken cancellationToken)
    {
        _db.JobPostings.Update(jobPosting);
        await _db.SaveChangesAsync(cancellationToken);
    }

    public async Task DeleteAsync(JobPosting jobPosting, CancellationToken cancellationToken)
    {
        _db.JobPostings.Remove(jobPosting);
        await _db.SaveChangesAsync(cancellationToken);
    }


    public async Task AddToChannelsAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.SourcingChannels
            .Where(sourcingChannel =>
                request.ChildIds.Contains(sourcingChannel.Id))
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    sourcingChannel =>
                        EF.Property<Guid?>(
                            sourcingChannel,
                            "OnboardingTask_Id"),
                    request.ParentId));
    }

    public async Task RemoveFromChannelsAsync(
        MultipleAssociationRequest request,
        CancellationToken cancellationToken)
    {
        await _db.SourcingChannels
            .Where(sourcingChannel =>
                request.ChildIds.Contains(sourcingChannel.Id) &&
                EF.Property<Guid?>(
                    sourcingChannel,
                    "OnboardingTask_Id") == request.ParentId)
            .ExecuteUpdateAsync(setters =>
                setters.SetProperty(
                    sourcingChannel =>
                        EF.Property<Guid?>(
                            sourcingChannel,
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
